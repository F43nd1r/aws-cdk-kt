package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.KeyPair
import software.amazon.awscdk.services.ec2.KeyPairProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.keyPair(id: String, initializer: @AwsCdkDsl KeyPair.() -> Unit = {}): KeyPair = KeyPair(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.keyPair(
  id: String,
  props: KeyPairProps,
  initializer: @AwsCdkDsl KeyPair.() -> Unit = {},
): KeyPair = KeyPair(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildKeyPair(id: String, initializer: @AwsCdkDsl KeyPair.Builder.() -> Unit = {}): KeyPair = KeyPair.Builder.create(this, id).apply(initializer).build()
