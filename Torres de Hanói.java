import time

def hanoi(n, origem, destino, auxiliar, movimentos, verbose=True):
    if n == 1:
        movimentos[0] += 1
        if verbose:
            print(f"Movimento {movimentos[0]}: Mover disco {n} de {origem} para {destino}")
    else:
        hanoi(n-1, origem, auxiliar, destino, movimentos, verbose)
        movimentos[0] += 1
        if verbose:
            print(f"Movimento {movimentos[0]}: Mover disco {n} de {origem} para {destino}")
        hanoi(n-1, auxiliar, destino, origem, movimentos, verbose)

def executar_hanoi(n, verbose=True):
    movimentos = [0]
    inicio = time.time()
    hanoi(n, 'A', 'C', 'B', movimentos, verbose)
    fim = time.time()
    tempo_total = fim - inicio
    return movimentos[0], tempo_total

# Formatação do tempo (HH:MM:SS:mm)
def formatar_tempo(segundos):
    horas = int(segundos // 3600)
    minutos = int((segundos % 3600) // 60)
    segundos = int(segundos % 60)
    milissegundos = int((segundos % 1) * 1000)
    return f"{horas:02}:{minutos:02}:{segundos:02}:{milissegundos:03}"

# Execução para as instâncias
instancias = [1, 10, 20, 30, 40, 41]

for n in instancias:
    print(f"\n--- Executando para {n} discos ---")
    if n <= 10:
        movimentos, tempo = executar_hanoi(n, verbose=True)
    else:
        movimentos, tempo = executar_hanoi(n, verbose=False)
    print(f"Tempo: {formatar_tempo(tempo)}")
    print(f"Movimentos: {movimentos}")