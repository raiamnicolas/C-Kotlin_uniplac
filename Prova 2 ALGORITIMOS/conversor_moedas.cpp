#include <iostream>
#include <string>
using namespace std;

int main() {
    // Declaração de variáveis
    string nomeDestino, nomeMoeda;
    int paisDestino;
    double valorReais, valorConvertido;
    
    // Entrada de dados para conversão de moeda
    cout << "Informe o destino (1-EUA/2-Argentina/3-Europa/4-Reino Unido/5-Chile): ";
    cin >> paisDestino;
    
    cout << "Informe o valor em Real: ";
    cin >> valorReais;
    
    // Estruturas condicionais para conversão de moeda
    if (paisDestino == 1) {
        valorConvertido = valorReais / 5.87;
        nomeDestino = "Estados Unidos";
        nomeMoeda = "Dolares";
    }
    else if (paisDestino == 2) {
        valorConvertido = valorReais / 6.69;
        nomeDestino = "Argentina";
        nomeMoeda = "Peso Argentino";
    }
    else if (paisDestino == 3) {
        valorConvertido = valorReais / 7.36;
        nomeDestino = "Europa";
        nomeMoeda = "Euro";
    }
    else if (paisDestino == 4) {
        valorConvertido = valorReais / 9.65;
        nomeDestino = "Reino Unido";
        nomeMoeda = "Libra";
    }
    else if (paisDestino == 5) {
        valorConvertido = valorReais / 0.0065;
        nomeDestino = "Chile";
        nomeMoeda = "Peso Chileno";
    }
    
    // Exibição dos resultados
    cout << "\n=== CONVERSÃO DE MOEDA ===" << endl;
    cout << "Destino: " << nomeDestino << endl;
    cout << "Valor convertido: " << valorConvertido << " " << nomeMoeda << endl;
    
    return 0;
}