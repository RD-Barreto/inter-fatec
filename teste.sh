#!/bin/bash

testes=($(ls testes))

for teste in "${testes[@]}"; do
	echo "========== "$teste" ==========="
	echo  "LINHAS ->" > output.txt
	./solucao < testes/"$teste" >> output.txt
	pr -m -t output.txt testes/"$teste"
	rm output.txt
	echo "-------------------------------"
done
