package com.faendir.awscdkkt.generated.services.secretsmanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.secretsmanager.SecretAttributes

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSecretAttributes(initializer: @AwsCdkDsl SecretAttributes.Builder.() -> Unit = {}): SecretAttributes = SecretAttributes.Builder().apply(initializer).build()
