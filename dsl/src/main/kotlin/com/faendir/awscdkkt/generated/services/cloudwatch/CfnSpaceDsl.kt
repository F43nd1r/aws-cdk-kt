package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnSpace
import software.amazon.awscdk.services.cloudwatch.CfnSpaceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSpace(
  id: String,
  props: CfnSpaceProps,
  initializer: @AwsCdkDsl CfnSpace.() -> Unit = {},
): CfnSpace = CfnSpace(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSpace(id: String, initializer: @AwsCdkDsl CfnSpace.Builder.() -> Unit = {}): CfnSpace = CfnSpace.Builder.create(this, id).apply(initializer).build()
