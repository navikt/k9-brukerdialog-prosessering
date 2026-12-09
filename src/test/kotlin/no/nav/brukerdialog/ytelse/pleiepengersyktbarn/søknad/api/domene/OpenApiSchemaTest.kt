package no.nav.brukerdialog.ytelse.pleiepengersyktbarn.søknad.api.domene

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo
import io.swagger.v3.core.converter.ModelConverters
import no.nav.brukerdialog.ytelse.pleiepengersyktbarn.søknad.api.domene.fosterhjemgodtgjørelse.Fosterhjemgodtgjørelse
import no.nav.brukerdialog.ytelse.pleiepengersyktbarn.søknad.api.domene.omsorgsstønad.Omsorgsstønad
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

internal class OpenApiSchemaTest {

    // swagger-core leser ikke @JsonSubTypes, så @Schema(discriminatorMapping) må holdes i synk manuelt.
    @ParameterizedTest
    @ValueSource(classes = [Omsorgsstønad::class, Fosterhjemgodtgjørelse::class])
    fun `OpenAPI discriminator mapping samsvarer med JsonSubTypes`(type: Class<*>) {
        val discriminator = ModelConverters.getInstance().readAllAsResolvedSchema(type).schema.discriminator

        val forventetMapping = type.getAnnotation(JsonSubTypes::class.java).value
            .associate { it.name to it.value.java.simpleName }

        assertEquals(type.getAnnotation(JsonTypeInfo::class.java).property, discriminator.propertyName)
        assertEquals(forventetMapping, discriminator.mapping.mapValues { it.value.substringAfterLast('/') })
    }
}
