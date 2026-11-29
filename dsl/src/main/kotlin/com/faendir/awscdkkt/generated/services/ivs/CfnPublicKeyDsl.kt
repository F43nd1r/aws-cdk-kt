package com.faendir.awscdkkt.generated.services.ivs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ivs.CfnPublicKey
import software.amazon.awscdk.services.ivs.CfnPublicKeyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPublicKey(id: String, initializer: @AwsCdkDsl CfnPublicKey.() -> Unit = {}): CfnPublicKey = CfnPublicKey(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPublicKey(
  id: String,
  props: CfnPublicKeyProps,
  initializer: @AwsCdkDsl CfnPublicKey.() -> Unit = {},
): CfnPublicKey = CfnPublicKey(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPublicKey(id: String, initializer: @AwsCdkDsl CfnPublicKey.Builder.() -> Unit = {}): CfnPublicKey = CfnPublicKey.Builder.create(this, id).apply(initializer).build()
