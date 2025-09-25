#include <iostream>
#include <string>
using namespace std;

int main() {
    // Variáveis para cálculo salarial de jogador
    double salarioBase;
    cout << "Informe o salário base: ";
    cin >> salarioBase;
    
    int quantidadePartidas;
    cout << "Informe a quantidade de partidas: ";
    cin >> quantidadePartidas;
    
    int quantidadeGols;
    cout << "Informe a quantidade de gols efetivos: ";
    cin >> quantidadeGols;
    
    int cartoesAmarelos;
    cout << "Informe o total de cartões amarelos: ";
    cin >> cartoesAmarelos;
    
    int cartoesVermelhos;
    cout << "Informe o total de cartões vermelhos: ";
    cin >> cartoesVermelhos;
    
    int totalFaltas;
    cout << "Informe o total de faltas cometidas: ";
    cin >> totalFaltas;
    
    int posicaoJogador;
    cout << "Informe a posição do jogador (1-Goleiro/2-Linha): ";
    cin >> posicaoJogador;
    
    int penaltisDefendidos;
    cout << "Informe a quantidade de pênaltis defendidos: ";
    cin >> penaltisDefendidos;
    
    int categoriaTime;
    cout << "Informe a categoria (1-Pequeno/2-Médio/3-Grande): ";
    cin >> categoriaTime;
    
    // Cálculo do valor por categoria
    double valorCategoria;
    if (categoriaTime == 1) {
        valorCategoria = 500;
    }
    else if (categoriaTime == 2) {
        valorCategoria = 1000;
    }
    else if (categoriaTime == 3) {
        valorCategoria = 2000;
    }
    
    // Cálculos dos bônus e penalidades
    double valorPartidas = quantidadePartidas * 100;
    
    double valorGols;
    if (quantidadeGols > 0) {
        valorGols = quantidadeGols * 300;
    } else {
        valorGols = 0;
    }
    
    double valorCartoesAmarelos;
    if (cartoesAmarelos == 0) {
        valorCartoesAmarelos = 0;
    }
    else if (cartoesAmarelos <= 5) {
        valorCartoesAmarelos = cartoesAmarelos * (-50);
    }
    else if (cartoesAmarelos > 5) {
        valorCartoesAmarelos = cartoesAmarelos * (-100);
    }
    
    double valorCartoesVermelhos;
    if (cartoesVermelhos == 0) {
        valorCartoesVermelhos = 0;
    }
    else {
        valorCartoesVermelhos = cartoesVermelhos * (-400);
    }
    
    double valorFaltas = totalFaltas * (-50.00);
    
    double valorPenaltis = penaltisDefendidos * 100;
    
    // Cálculo do salário total
    double salarioTotal = salarioBase * valorCategoria + valorPartidas + valorGols + 
                         valorCartoesAmarelos + valorCartoesVermelhos + valorFaltas + valorPenaltis;
    
    // Exibição dos resultados
    cout << "\n=== CÁLCULO SALARIAL ===" << endl;
    cout << "Valor da categoria: " << valorCategoria << endl;
    cout << "Valor das partidas: " << valorPartidas << endl;
    cout << "Valor dos gols: " << valorGols << endl;
    cout << "Valor cartões amarelos: " << valorCartoesAmarelos << endl;
    cout << "Valor cartões vermelhos: " << valorCartoesVermelhos << endl;
    cout << "Valor faltas: " << valorFaltas << endl;
    cout << "Valor pênaltis defendidos: " << valorPenaltis << endl;
    cout << "Salário base: " << salarioBase << endl;
    cout << "Salário total: " << salarioTotal << endl;
    
    return 0;
}