#include <stdio.h>
#include <stdlib.h>
#include <string.h>

char conversao(char c)
{
	if (c >= 'A' && c <= 'C')
		return '2';
	if (c >= 'D' && c <= 'F')
		return '3';
	if (c >= 'G' && c <= 'I')
		return '4';
	if (c >= 'J' && c <= 'L')
		return '5';
	if (c >= 'M' && c <= 'O')
		return '6';
	if (c >= 'P' && c <= 'S')
		return '7';
	if (c >= 'T' && c <= 'V')
		return '8';
	if (c >= 'W' && c <= 'Z')
		return '9';
	return 0;
}

int main(void)
{
	int tamanho;
	size_t buf_size;
	char* palavra;
	scanf("%d", &tamanho);
	scanf("\n");
	char** lista = malloc(sizeof(char*) * tamanho);
	int j;

	for(int i = 0; i < tamanho; i++) {
		getline(&palavra, &buf_size, stdin);
		lista[i] = palavra;
		palavra = NULL;
	}
	for(int i = 0; i < tamanho; i++) {
		j = 0;
		while (lista[i][j] != '\n' && lista[i][j] != '\0') {
			printf("%c", conversao(lista[i][j++]));
		}
		printf("\n");
	}
	for(int i = 0; i < tamanho; i++) {
		free(lista[i]);
	}
	free(lista);
	return 0;
}
