/**
 * PW2 by Rodrigo Prestes Machado
 *
 * PW2 is licensed under a
 * Creative Commons Attribution 4.0 International License.
 * You should have received a copy of the license along with this
 * work. If not, see <http://creativecommons.org/licenses/by/4.0/>.
*/
package dev.pw2;

import io.micrometer.core.instrument.DistributionSummary;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
public class Checker {

    private final MeterRegistry registry;
    private final DistributionSummary histogram;
    private final Timer timer;

    // Armazena o maior número par encontrado
    private long highestEven = 1;

    @Inject
    public Checker(MeterRegistry registry) {
        this.registry = registry;
        this.histogram = DistributionSummary.builder("histogram")
                .description("Distribuicao dos numeros consultados")
                .register(registry);
        this.timer = Timer.builder("timer")
                .description("Tempo de execucao do metodo check")
                .register(registry);
        registry.gauge("highestEven", this, Checker::highestEven);
    }

    @GET
    @Path("/{number}")
    @Produces(MediaType.TEXT_PLAIN)
    public String check(@PathParam("number") long number) {
        return timer.record(() -> {
            registry.counter("counter").increment();
            this.histogram.record(number);
            if (number < 1) {
                return "The number must be > 1";
            }
            if (number % 2 == 1) {
                return number + ": Odd";
            }
            if (number > highestEven) {
                this.highestEven = number;
            }
            return number + ": Even";
        });
    }

    public long highestEven() {
        return this.highestEven;
    }
}
