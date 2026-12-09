package com.l3vram.bank.customer.domain.model;

import com.l3vram.bank.customer.domain.exception.DomainValidationException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CustomerTest {

    @Test
    void createBuildsActiveCustomerWithTrimmedData() {
        Customer customer = Customer.create("  Jose Lema ", Gender.MALE, 30, " 1234567890 ",
                "Otavalo sn y principal", "098254785", "hash");

        assertThat(customer.getId()).isNull();
        assertThat(customer.isActive()).isTrue();
        assertThat(customer.getName()).isEqualTo("Jose Lema");
        assertThat(customer.getIdentification()).isEqualTo("1234567890");
        assertThat(customer.getPassword()).isEqualTo("hash");
    }

    @Test
    void createRejectsNonPositiveAge() {
        assertThatThrownBy(() -> Customer.create("Jose Lema", Gender.MALE, 0, "1234567890", null, null, "hash"))
                .isInstanceOf(DomainValidationException.class)
                .hasMessage("La edad debe ser mayor a 0");
    }

    @Test
    void createRequiresNameIdentificationAndPassword() {
        assertThatThrownBy(() -> Customer.create(" ", Gender.MALE, 30, "1234567890", null, null, "hash"))
                .isInstanceOf(DomainValidationException.class);
        assertThatThrownBy(() -> Customer.create("Jose Lema", Gender.MALE, 30, null, null, null, "hash"))
                .isInstanceOf(DomainValidationException.class);
        assertThatThrownBy(() -> Customer.create("Jose Lema", Gender.MALE, 30, "1234567890", null, null, ""))
                .isInstanceOf(DomainValidationException.class);
    }

    @Test
    void deactivateAndActivateToggleStatus() {
        Customer customer = Customer.create("Jose Lema", Gender.MALE, 30, "1234567890", null, null, "hash");

        customer.deactivate();
        assertThat(customer.isActive()).isFalse();

        customer.activate();
        assertThat(customer.isActive()).isTrue();
    }

    @Test
    void updatePersonalDataKeepsIdentityAndValidates() {
        Customer customer = Customer.restore(7L, "Jose Lema", Gender.MALE, 30, "1234567890", null, null, "hash", true);

        customer.updatePersonalData("Marianela Montalvo", Gender.FEMALE, 25, "0987654321", "Amazonas", "097548965");

        assertThat(customer.getId()).isEqualTo(7L);
        assertThat(customer.getName()).isEqualTo("Marianela Montalvo");
        assertThat(customer.getGender()).isEqualTo(Gender.FEMALE);
        assertThatThrownBy(() -> customer.updatePersonalData("", Gender.FEMALE, 25, "0987654321", null, null))
                .isInstanceOf(DomainValidationException.class);
    }
}
