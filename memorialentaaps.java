package organizacaoarquiteturacomp;

class memorialentaaps {
    public static void main(String[] args) {
        // definir tamanho de matriz
        int tamanho = 10000; 
        int[][] matriz = new int[tamanho][tamanho];
        
        System.out.println("--- APS: O Mistério da Memória Lenta ---");
        System.out.println("Tamanho da matriz é: " + tamanho + " x " + tamanho);
        System.out.println("Preparando dados...");

        // for loop para gerar espaço de matriz
        for (int linhaHorizontal = 0; linhaHorizontal < tamanho; linhaHorizontal++) {
            for (int colunaVertical = 0; colunaVertical < tamanho; colunaVertical++) {
                matriz[linhaHorizontal][colunaVertical] = 1;
            }
        }

        // --- TESTE 1: JEITO INTELIGENTE (LINHA POR LINHA / LOCALIDADE) ---
        long somaLinha = 0;
        long inicioLinha = System.currentTimeMillis();

        for (int linhaHorizontal = 0; linhaHorizontal < tamanho; linhaHorizontal++) {       // Fixa a linha
            for (int colunaVertical = 0; colunaVertical < tamanho; colunaVertical++) {   // Percorre as colunas vizinhas
                somaLinha += matriz[linhaHorizontal][colunaVertical];
            }
        }

        long fimLinha = System.currentTimeMillis();
        long tempoLinha = fimLinha - inicioLinha;
        System.out.println("\n[1] Tempo por LINHA: " + tempoLinha + " ms");


        // --- TESTE 2: JEITO LENTO (COLUNA POR COLUNA / SALTO) ---
        long somaColuna = 0;
        long inicioColuna = System.currentTimeMillis();

        // INVERSÃO: O loop de colunaVertical agora fica por fora
        for (int colunaVertical = 0; colunaVertical < tamanho; colunaVertical++) {       // Fixa a coluna
            for (int linhaHorizontal = 0; linhaHorizontal < tamanho; linhaHorizontal++) {   // Pula de linha em linha
                somaColuna += matriz[linhaHorizontal][colunaVertical];
            }
        }

        long fimColuna = System.currentTimeMillis();
        long tempoColuna = fimColuna - inicioColuna;
        System.out.println("[2] Tempo por COLUNA: " + tempoColuna + " ms");

        // --- CONCLUSÃO PARA O RELATÓRIO ---
        System.out.println("\n--- RESULTADO FINAL ---");
        if (tempoColuna > tempoLinha) {
            double diferenca = (double) tempoColuna / tempoLinha;
            System.out.printf("O jeito lento foi %.2fx mais demorado!%n", diferenca);
        }
    }

    
}