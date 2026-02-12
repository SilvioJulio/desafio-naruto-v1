# 🍥 Desafio Naruto V1 - Academia DB

Projeto desenvolvido em **Java 21** focado nos fundamentos de **Programação Orientada a Objetos (POO)**. O sistema simula o gerenciamento de personagens e técnicas do universo Naruto, aplicando conceitos de herança, polimorfismo, interfaces e validações rigorosas de dados.

### 🏗️ Arquitetura de Classes e Lógica

O projeto demonstra a extensibilidade do código através de uma hierarquia clara:

*   **`Personagem` (Classe Abstrata)**: Define o esqueleto essencial. Utiliza a interface `Map<String, Jutsu>` para gerenciar habilidades, garantindo que cada personagem possua um arsenal único com danos específicos.
*   **`NinjaInterface`**: Define o contrato obrigatório para as ações `usarJutsu()` e `desviar()`, padronizando o comportamento de combate.
*   **Especializações**:
    *   `NinjaDeGenjutsu`: Foco em ilusão.
    *   `NinjaDeNinjutsu`: Manipulação elementar.
    *   `NinjaDeTaijutsu`: Combate físico e força bruta.

### 🛡️ Integridade de Dados (ValidadorPersonagem)

Implementamos uma camada de proteção robusta na classe `ValidadorPersonagem` para garantir que nenhum objeto seja instanciado em estado inválido (**Fail-Fast**):

*   **Validação de Identidade**: Nomes não podem ser nulos ou vazios.
*   **Gestão de Recursos**: Validação de `chakra` e `vida` para impedir valores negativos no nascimento do personagem.
*   **Controle de Jutsus**: O `Map` de jutsus é validado quanto ao limite máximo de entradas e integridade do objeto `Jutsu` (nome e dano).

### 🧪 Qualidade de Código e Testes

A integridade das regras de negócio é garantida via:
*   **`PersonagemTest`**: Suite de testes unitários utilizando **JUnit 5**.
*   **Execução**:
    ```bash
    mvn test
    ```

### 🔐 Segurança e Dependências

#### Vulnerabilidade CVE-2025-22235
Este projeto utiliza a dependência `springdoc-openapi`, mas **não está vulnerável** à falha **CVE-2025-22235**.
- **Análise:** A falha exige o *Spring Boot Actuator* em ambiente web ativo. Como este é um projeto de **POO/Console**, a superfície de ataque é inexistente.

### 🚀 Como Executar

1.  **Compilar:**
    ```bash
    mvn clean compile
    ```
2.  **Executar App:**
    ```bash
    mvn exec:java -Dexec.mainClass="com.academiadb.App"
    ```

---
*Este projeto faz parte do desafio técnico da Academia DB.*
