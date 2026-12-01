import tkinter as tk
from tkinter import ttk

root = tk.Tk()
root.title("Calculadora")
root.geometry("600x800")

root.rowconfigure(1, weight=1)
root.columnconfigure(0, weight=2)
root.columnconfigure(1, weight=2)
root.columnconfigure(2, weight=2)
root.columnconfigure(3, weight=4)

opcion = ["Normal", "Científica"]
selected_option = tk.StringVar(root)
selected_option.set(opcion[0])
# Menú desplegable para modo normal o científica
display_frame = tk.Frame(root)
menuOp = ttk.Combobox(display_frame,
    textvariable=selected_option,
    values=opcion,
    state="readonly",
    width=11
)
# Campo de texto para la pantalla de la calculadora
pantalla = tk.Entry(display_frame, background="black", foreground="white")
pantalla.insert(0, "0")

# Añadir el menu y la pantalla 
display_frame.grid(row=0, column=0, columnspan=4, pady=10)
menuOp.grid(row=0, column=0, padx=10, pady=10)
pantalla.grid(row=0, column=1, padx=10, pady=10)

# Contenedores para los botones de números y operadores
buttons_frame = tk.Frame(root)
buttons_frame.grid(row=1, column=0, columnspan=4, sticky="n")

num_frame = tk.Frame(buttons_frame)
ops_frame = tk.Frame(buttons_frame)
num_frame.grid(row=0, column=0)
ops_frame.grid(row=0, column=1)

bNums = ["1", "2", "3", "4", "5", "6", "7", "8", "9", "0"]
bOps = ["+", "-", "*", "/", "="]

for i, number in enumerate(bNums):
    row = i // 3
    col = i % 3
    button = tk.Button(num_frame, text=number, width=5, height=2)
    button.grid(row=row, column=col, padx=5, pady=5)

for i, operator in enumerate(bOps):
    button = tk.Button(ops_frame, text=operator, width=5, height=2)
    button.grid(row=i, column=0, padx=5, pady=5)

root.mainloop()