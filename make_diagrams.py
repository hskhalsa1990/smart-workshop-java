import io
import matplotlib; matplotlib.use("Agg")
import matplotlib.pyplot as plt
from PIL import Image

plt.style.use("dark_background")

def spin(name, title, nodes, edges):
    fig = plt.figure(figsize=(6, 5), dpi=90)
    ax = fig.add_subplot(projection="3d")
    for a, b in edges:
        ax.plot(*zip(nodes[a], nodes[b]), color="#888888")
    for i, (label, p) in enumerate(nodes.items()):
        ax.scatter(*p, s=260, color=plt.cm.cool(i / len(nodes)))
        ax.text(p[0], p[1], p[2] + .25, label, ha="center")
    ax.set_title(title); ax.set_axis_off()
    frames = []
    for angle in range(0, 360, 8):
        ax.view_init(22, angle)
        buf = io.BytesIO(); fig.savefig(buf, format="png")
        frames.append(Image.open(buf).convert("P"))
    frames[0].save(name, save_all=True, append_images=frames[1:], duration=90, loop=0)
    plt.close(fig)

spin("classes.gif", "Class design",
     {"Workshop": (0, 0, 2), "Machine": (0, 0, 1), "Sensor": (1.5, .5, 1),
      "Lathe": (-1, -1, 0), "Compressor": (1, 1, 0)},
     [("Workshop", "Machine"), ("Machine", "Sensor"), ("Lathe", "Machine"), ("Compressor", "Machine")])
spin("flow.gif", "Alert flow",
     {"Reading": (-1.5, 0, 0), "Machine": (0, -1.5, .5), "Limit check": (1.5, 0, 1), "Alert": (0, 1.5, 1.5)},
     [("Reading", "Machine"), ("Machine", "Limit check"), ("Limit check", "Alert")])
