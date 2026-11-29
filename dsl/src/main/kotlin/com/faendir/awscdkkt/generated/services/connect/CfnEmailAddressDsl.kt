package com.faendir.awscdkkt.generated.services.connect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connect.CfnEmailAddress
import software.amazon.awscdk.services.connect.CfnEmailAddressProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEmailAddress(
  id: String,
  props: CfnEmailAddressProps,
  initializer: @AwsCdkDsl CfnEmailAddress.() -> Unit = {},
): CfnEmailAddress = CfnEmailAddress(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEmailAddress(id: String, initializer: @AwsCdkDsl CfnEmailAddress.Builder.() -> Unit = {}): CfnEmailAddress = CfnEmailAddress.Builder.create(this, id).apply(initializer).build()
