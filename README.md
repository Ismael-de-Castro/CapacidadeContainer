# revisão1exe3 — Controle de Embarque em Container

Este programa simula o processo de **embarque de itens em um container**, controlando peso, quantidade de itens e verificando se o embarque está autorizado de acordo com a porcentagem ocupada da capacidade total.

Ele funciona de forma interativa, permitindo que o usuário informe vários itens até que:
- Um **peso negativo** seja digitado, ou  
- O **container atinja sua capacidade máxima**

---

## 🚢 Funcionalidades

✔️ Solicita a **capacidade máxima** do container  
✔️ Permite cadastrar vários itens com:
- Peso unitário  
- Quantidade de unidades  

✔️ Calcula automaticamente:
- Peso total embarcado  
- Porcentagem ocupada  
- Quantidade total de itens  

✔️ Verifica:
- Se o peso do item ultrapassa a capacidade restante  
- Se o embarque está autorizado (**≥ 80% da capacidade**)  
- Se o container atingiu o máximo permitido  

✔️ Exibe um **relatório final** com peso total, total de itens e status da autorização.

