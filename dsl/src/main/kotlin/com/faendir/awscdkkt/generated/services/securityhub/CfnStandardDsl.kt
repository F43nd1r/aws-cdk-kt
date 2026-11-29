package com.faendir.awscdkkt.generated.services.securityhub

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.securityhub.CfnStandard
import software.amazon.awscdk.services.securityhub.CfnStandardProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnStandard(
  id: String,
  props: CfnStandardProps,
  initializer: @AwsCdkDsl CfnStandard.() -> Unit = {},
): CfnStandard = CfnStandard(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnStandard(id: String, initializer: @AwsCdkDsl CfnStandard.Builder.() -> Unit = {}): CfnStandard = CfnStandard.Builder.create(this, id).apply(initializer).build()
