package com.faendir.awscdkkt.generated.services.kms

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.kms.CfnKey
import software.amazon.awscdk.services.kms.CfnKeyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnKey(id: String, initializer: @AwsCdkDsl CfnKey.() -> Unit = {}): CfnKey = CfnKey(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnKey(
  id: String,
  props: CfnKeyProps,
  initializer: @AwsCdkDsl CfnKey.() -> Unit = {},
): CfnKey = CfnKey(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnKey(id: String, initializer: @AwsCdkDsl CfnKey.Builder.() -> Unit = {}): CfnKey = CfnKey.Builder.create(this, id).apply(initializer).build()
