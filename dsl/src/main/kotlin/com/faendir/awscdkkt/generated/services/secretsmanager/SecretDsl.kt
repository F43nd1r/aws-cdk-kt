package com.faendir.awscdkkt.generated.services.secretsmanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.secretsmanager.Secret
import software.amazon.awscdk.services.secretsmanager.SecretProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.secret(id: String, initializer: @AwsCdkDsl Secret.() -> Unit = {}): Secret = Secret(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.secret(
  id: String,
  props: SecretProps,
  initializer: @AwsCdkDsl Secret.() -> Unit = {},
): Secret = Secret(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildSecret(id: String, initializer: @AwsCdkDsl Secret.Builder.() -> Unit = {}): Secret = Secret.Builder.create(this, id).apply(initializer).build()
