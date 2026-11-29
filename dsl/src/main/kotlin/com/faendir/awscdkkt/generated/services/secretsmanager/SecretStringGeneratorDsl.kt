package com.faendir.awscdkkt.generated.services.secretsmanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.secretsmanager.SecretStringGenerator

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSecretStringGenerator(initializer: @AwsCdkDsl SecretStringGenerator.Builder.() -> Unit = {}): SecretStringGenerator = SecretStringGenerator.Builder().apply(initializer).build()
