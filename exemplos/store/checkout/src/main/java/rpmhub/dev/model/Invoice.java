/**
 * PW2 by Rodrigo Prestes Machado
 *
 * PW2 is licensed under a
 * Creative Commons Attribution 4.0 International License.
 * You should have received a copy of the license along with this
 * work. If not, see <http://creativecommons.org/licenses/by/4.0/>.
*/
package rpmhub.dev.model;

/**
 * Represents an invoice for a purchase made in a store.
 */
public class Invoice {

    /**
     * The card number used for payment.
     */
    private String cardNumber;

    /**
     * The value of the purchase.
     */
    private String value;

    /**
     * Whether the payment has been made or not.
     */
    private boolean payment;

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean isPayment() {
        return payment;
    }

    public void setPayment(boolean payment) {
        this.payment = payment;
    }

}
