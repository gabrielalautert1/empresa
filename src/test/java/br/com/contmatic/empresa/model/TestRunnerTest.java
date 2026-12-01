
package br.com.contmatic.empresa.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.lang.reflect.Constructor;

import org.junit.Test;
import org.junit.runner.Description;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class TestRunnerTest {

    @Test
    public void deve_executar_construtor_privado() throws Exception {
        Constructor<TestRunner> construtor = TestRunner.class.getDeclaredConstructor();
        construtor.setAccessible(true);
        assertNotNull(construtor.newInstance());
    }

    @Test
    public void deve_executar_todos_os_testes() {
        TestRunner.main(new String[0]);
    }

    @Test
    public void deve_registrar_resultado_com_falha() throws Exception {
        Result resultado = new Result();
        resultado.createListener().testFailure(new Failure(
                Description.createTestDescription(TestRunnerTest.class, "testeSimulado"),
                new AssertionError("Falha simulada")));
        assertEquals(1, resultado.getFailureCount());
        TestRunner.registrarResultado(resultado);
    }
}
