package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnApplicationStatusCheck
import software.amazon.awscdk.services.ec2.CfnApplicationStatusCheckProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApplicationStatusCheck(
  id: String,
  props: CfnApplicationStatusCheckProps,
  initializer: @AwsCdkDsl CfnApplicationStatusCheck.() -> Unit = {},
): CfnApplicationStatusCheck = CfnApplicationStatusCheck(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnApplicationStatusCheck(id: String, initializer: @AwsCdkDsl CfnApplicationStatusCheck.Builder.() -> Unit = {}): CfnApplicationStatusCheck = CfnApplicationStatusCheck.Builder.create(this, id).apply(initializer).build()
