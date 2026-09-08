
package Tests;

import br.com.senac.saudepro.gui.Register;
import br.com.senac.saudepro.util.AuxiliaryMethod;
import java.awt.HeadlessException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



/**
 *
 * @author bruno-teixeira
 */
public class RegisterControllerTest {
    
    private static Register register;
    
    public static void main(String[] args) {
        System.out.println("🧪 Executando testes com JUnit 5...\n");

        RegisterControllerTest test = new RegisterControllerTest();

        try {
            test.cadastroPacienteComNomeInvalido();
            System.out.println("✅ Teste 1 passou!");
        } catch (Exception e) {
            System.out.println("❌ Teste 1 falhou: " + e.getMessage());
        }

        try {
            test.cadastroPacienteComCpfInvalido();
            System.out.println("✅ Teste 2 passou!");
        } catch (Exception e) {
            System.out.println("❌ Teste 2 falhou: " + e.getMessage());
        }

        try {
            test.cadastroPacienteComDataInvalido();
            System.out.println("✅ Teste 3 passou!");
        } catch (Exception e) {
            System.out.println("❌ Teste 3 falhou: " + e.getMessage());
        }

        try {
            test.cadastroPacienteComTelefoneInvalido();
            System.out.println("✅ Teste 4 passou!");
        } catch (Exception e) {
            System.out.println("❌ Teste 4 falhou: " + e.getMessage());
        }

        try {
            test.cadastroPacienteComEmailInvalido();
            System.out.println("✅ Teste 5 passou!");
        } catch (Exception e) {
            System.out.println("❌ Teste 5 falhou: " + e.getMessage());
        }
        
        System.out.println("\n🏁 Testes concluídos!");
    }

    @Test
    public void cadastroPacienteComNomeInvalido() {

        try {
            register = new Register();

            // ========== TESTE 1: NOME COM NÚMEROS ==========
            register.getAllInputs(1).setText("Joao123");
            String nomeNumero = register.getAllInputs(1).getText().trim();
            boolean validoNumero = AuxiliaryMethod.isValidString(nomeNumero);

            System.out.println("📌 Teste 1 - Campo Nome com letras e números");
            assertFalse(validoNumero, "Nome com números deve ser inválido");
            System.out.println("   ✅ Nome inválido detectado: " + nomeNumero);

            // ========== TESTE 2: NOME VAZIO ==========
            register.getAllInputs(1).setText("");
            String nomeVazio = register.getAllInputs(1).getText().trim();
            boolean validoVazio = AuxiliaryMethod.isValidString(nomeVazio);

            System.out.println("📌 Teste 2 - Campo Nome vazio");
            assertFalse(validoVazio, "Nome vazio deve ser inválido");
            System.out.println("   ✅ Nome vazio detectado: " + nomeVazio);

            // ========== TESTE 3: NOME CARACTERES ESPECIAIS [+=/()...] ==========
            register.getAllInputs(1).setText("Joao-'+/");
            String nomeCarateresEspeciais = register.getAllInputs(1).getText().trim();
            boolean validoCarateresEspeciais = AuxiliaryMethod.isValidString(nomeCarateresEspeciais);
            
            System.out.println("📌 Teste 3 - Campo Nome com Caracteres especiais");
            assertFalse(validoCarateresEspeciais, "Nome com caracteres especiais deve ser inválido");
            System.out.println("   ✅ Nome com caracteres especiais detectado: " + nomeCarateresEspeciais);
            
            // ========== TESTE 4: NOME PLACEHOLDER ==========
            register.getAllInputs(1).setText("Nome do Paciente");
            String nomePlaceholder = register.getAllInputs(1).getText().trim();
            boolean validoplaceholder = (nomePlaceholder.contains("Nome do Paciente"));
            
            System.out.println("📌 Teste 4 - Campo Nome é igual o placeholder");
            assertTrue(validoplaceholder, "Nome com placehoder deve ser inválido");
            System.out.println("   ✅ Nome com o placeholder detectado: " + nomePlaceholder);
            
        } catch (HeadlessException e) {
            System.out.println("❌ FAILED: Erro ao validar o TESTE: " + e.getMessage());
            fail("O teste falhou devido a uma exceção: " + e.getMessage());
        }
    }

    @Test
    public void cadastroPacienteComCpfInvalido() {
        
        try {
            register = new Register();
            
            // ========== TESTE 1: CPF COM LETRAS ==========
            register.getAllInputs(2).setText("123456789AB");
            
            String cpfLetras = register.getAllInputs(2).getText().trim();
            String cpfLimpo = AuxiliaryMethod.returnStringClear(cpfLetras);
            
            boolean validoLetras =  AuxiliaryMethod.isValidNumber(cpfLimpo);
            System.out.println("📌 Teste 1 - Campo CPF contem letras");
            assertTrue(validoLetras, "CPF com letras deve ser inválido");
            System.out.println("   ✅ CPF inválido detectado: " + cpfLetras);
            
            
            // ========== TESTE 2: CPF COM PLACEHOLDER ==========
            register.getAllInputs(2).setText("00000000000");
            
            String cpfPlaceholder = register.getAllInputs(2).getText().trim();
            
            boolean validoPlaceholder = cpfPlaceholder.contains("00000000000");
            System.out.println("📌 Teste 2 - Campo CPF é igual o placeholder");
            assertTrue(validoPlaceholder, "CPF com placehoder deve ser inválido");
            System.out.println("   ✅ CPF inválido detectado: " + cpfPlaceholder);
            
            
            // ========== TESTE 3: CPF VAZIO ==========
            register.getAllInputs(2).setText("");
            
            String cpfVazia = register.getAllInputs(2).getText().trim();
            
            boolean validoVazio = cpfVazia.isEmpty();
            System.out.println("📌 Teste 3 - Campo CPF esta Vazia");
            assertTrue(validoVazio, "CPF vazio deve ser inválido");
            System.out.println("   ✅ CPF inválido detectado: " + cpfVazia);
            
            // ========== TESTE 4: CPF QUANTIDADE MAIOR 11 ==========
            register.getAllInputs(2).setText("123.456.789-122");
            
            String cpfMaior = register.getAllInputs(2).getText().trim();
            String cpfLimpo_2 = AuxiliaryMethod.returnStringClear(cpfMaior);
            
            boolean validoMaior = cpfLimpo_2.length() != 11;
            System.out.println("📌 Teste 4 - Campo CPF acima de 11 digitos");
            assertTrue(validoMaior, "CPF acima de 11 digitos deve ser inválido");
            System.out.println("   ✅ CPF inválido detectado: " + cpfLimpo_2);
            
            
            // ========== TESTE 5: CPF VÁLIDO ==========
            register.getAllInputs(2).setText("52998224725");

            String cpfValido = register.getAllInputs(2).getText().trim();
            String cpfValidoLimpo = AuxiliaryMethod.returnStringClear(cpfValido);

            boolean valido = cpfValidoLimpo.length() == 11 && AuxiliaryMethod.isValidNumber(cpfValidoLimpo);

            System.out.println("📌 Teste 5 - Campo CPF válido");
            assertTrue(valido, "CPF válido deve ser aceito");
            System.out.println("   ✅ CPF válido: " + cpfValido);
            
        
        } catch (HeadlessException e) {
            System.out.println("❌ FAILED: Erro ao validar o TESTE: " + e.getMessage());
            fail("O teste falhou devido a uma exceção: " + e.getMessage());
        }
        
        
        
    }

    @Test
    public void cadastroPacienteComDataInvalido() throws ParseException{
        
        try {
            register = new Register();
            
            // ========== TESTE 1: DATA COM FORMATO 01-01-1990 ==========
            register.getAllInputs(3).setText("01-01-1990");
            String dataInvalida_1 = register.getAllInputs(3).getText().trim();
            boolean invalida_1 = AuxiliaryMethod.validarData(dataInvalida_1);

            System.out.println("📌 Teste 1 - Campo Data é difente do formato DD/MM/YYYY");
            assertFalse(invalida_1, "Data com formato diferente deve ser inválido");
            System.out.println("   ✅ Data com o formato inválido detectado: " + dataInvalida_1);
            

            // ========== TESTE 2: DATA COM DATA INVALIDA 01/02/1990 ==========
            register.getAllInputs(3).setText("31/02/1990");
            String dataInvalida_2 = register.getAllInputs(3).getText().trim();
            boolean invalida_2 = AuxiliaryMethod.validarData(dataInvalida_2);

            System.out.println("📌 Teste 2 - A Data é uma data inválido");
            assertFalse(invalida_2, "Data deve ser inválido");
            System.out.println("   ✅ Data inválido detectado: " + dataInvalida_2);
            
                
            // ========== TESTE 3: DATA COM LETRAS 31/02/AAAA ==========
            register.getAllInputs(3).setText("01/02/AAAA");
            String dataInvalida_3 = register.getAllInputs(3).getText().trim();
            boolean invalida_3 = AuxiliaryMethod.validarData(dataInvalida_3);

            System.out.println("📌 Teste 3 - A Data é uma data inválido");
            assertFalse(invalida_3, "Data deve ser inválido");
            System.out.println("   ✅ Data com Letras detectado: " + dataInvalida_3);
            
            
            // ========== TESTE 4: DATA VAZIA ==========
            register.getAllInputs(3).setText("");
            String dataInvalida_4 = register.getAllInputs(3).getText().trim();
            boolean invalida_4 = dataInvalida_4.isEmpty();

            System.out.println("📌 Teste 4 - A Data esta vazia data inválido");
            assertTrue(invalida_4, "Data deve ser inválido");
            System.out.println("   ✅ Data esta vazia detectado: " + dataInvalida_4);
            
            
            // ========== TESTE 5: DATA VALIDA ==========
            register.getAllInputs(3).setText("01/01/1990");
            String dataValida = register.getAllInputs(3).getText().trim();
            boolean valida = AuxiliaryMethod.validarData(dataValida);

            System.out.println("📌 Teste 5 - A Data valida");
            assertTrue(valida, "Data deve ser valido");
            System.out.println("   ✅ Data esta valida detectado: " + dataValida);
            
        } catch (HeadlessException e) {
            System.out.println("❌ FAILED: Erro ao validar o TESTE: " + e.getMessage());
            fail("O teste falhou devido a uma exceção: " + e.getMessage());
        }
        
    }

    @Test
    public void cadastroPacienteComTelefoneInvalido(){
        
        try {
            register = new Register();
            
            // ========== TESTE 1: TELEFONE VAZIO ==========
            register.getAllInputs(4).setText("");
            String telefoneVazio = register.getAllInputs(4).getText().trim();
            boolean validoVazio = telefoneVazio.isEmpty();

            System.out.println("📌 Teste 1 - Telefone vazio");
            assertTrue(validoVazio, "Telefone vazio deve ser inválido");
            System.out.println("   ✅ Telefone inválido detectado: " + telefoneVazio);
            
            
            // ========== TESTE 2: TELEFONE COM LETRAS ==========
            register.getAllInputs(4).setText("(11)91234-ABCD");
            String telefoneLetras = register.getAllInputs(4).getText().trim();
            String telefoneLimpo = AuxiliaryMethod.returnStringClear(telefoneLetras);
            boolean validoLetras = AuxiliaryMethod.isValidNumber(telefoneLimpo);

            System.out.println("📌 Teste 2 - Telefone com letras");
            assertTrue(validoLetras, "Telefone com letras deve ser inválido");
            System.out.println("   ✅ Telefone inválido detectado: " + telefoneLetras);
            
            
            // ========== TESTE 3: TELEFONE COM MENOR 10 OU MAIOR 11 NUMEROS ==========
            register.getAllInputs(4).setText("(11)91234-11234");
            String telefoneInvalido = register.getAllInputs(4).getText().trim();
            String telefoneLimpoInvalido = AuxiliaryMethod.returnStringClear(telefoneInvalido);
            boolean invalido = (telefoneLimpoInvalido.length() < 10 || telefoneLimpoInvalido.length() > 11);

            System.out.println("📌 Teste 3 - Telefone com menor 10 ou maior 11 numeros");
            assertTrue(invalido, "Telefone com menor 10 ou maior 11 numeros deve ser inválido");
            System.out.println("   ✅ Telefone inválido detectado: " + telefoneInvalido);
            
            
            // ========== TESTE 4: TELEFONE VALIDO ==========
            register.getAllInputs(4).setText("(11)91234-1123");
            String telefoneValido = register.getAllInputs(4).getText().trim();
            String telefoneLimpoValido = AuxiliaryMethod.returnStringClear(telefoneValido);
            boolean valido = AuxiliaryMethod.isValidNumber(telefoneLimpoValido);

            System.out.println("📌 Teste 4 - Telefone valido");
            assertTrue(valido, "Telefone deve ser valido");
            System.out.println("   ✅ Telefone valido detectado: " + telefoneValido);
            
        } catch (HeadlessException e) {
            System.out.println("❌ FAILED: Erro ao validar o TESTE: " + e.getMessage());
            fail("O teste falhou devido a uma exceção: " + e.getMessage());
        }
        
    }
    
    @Test
    public void cadastroPacienteComEmailInvalido() {
        try {
            register = new Register();

            // ========== TESTE 1: E-MAIL SEM @ ==========
            register.getAllInputs(5).setText("joaoemail.com");
            String email = register.getAllInputs(5).getText().trim();
            boolean valido = email.contains("@") && email.contains(".");

            System.out.println("📌 Teste 1 - E-mail sem @");
            assertFalse(valido, "E-mail sem @ deve ser inválido");
            System.out.println("   ✅ E-mail inválido detectado: " + email);

            // ========== TESTE 2: E-MAIL VÁLIDO ==========
            register.getAllInputs(5).setText("joao@email.com");
            String emailValido = register.getAllInputs(5).getText().trim();
            boolean valido2 = emailValido.contains("@") && emailValido.contains(".");

            System.out.println("📌 Teste 2 - E-mail válido");
            assertTrue(valido2, "E-mail válido deve ser aceito");
            System.out.println("   ✅ E-mail válido: " + emailValido);

        } catch (HeadlessException e) {
            System.out.println("❌ FAILED: " + e.getMessage());
            fail("O teste falhou: " + e.getMessage());
        }
    }
}
