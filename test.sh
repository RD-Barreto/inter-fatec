#!/bin/bash

cts=($(ls testes))

for caso in "${cts[@]}"; do
	resultado=$(./solucao < testes/"$caso")
	printf "$caso ---> $resultado\n"
done
