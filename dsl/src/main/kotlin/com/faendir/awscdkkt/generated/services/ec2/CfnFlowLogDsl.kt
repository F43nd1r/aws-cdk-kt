package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnFlowLog
import software.amazon.awscdk.services.ec2.CfnFlowLogProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFlowLog(
  id: String,
  props: CfnFlowLogProps,
  initializer: @AwsCdkDsl CfnFlowLog.() -> Unit = {},
): CfnFlowLog = CfnFlowLog(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFlowLog(id: String, initializer: @AwsCdkDsl CfnFlowLog.Builder.() -> Unit = {}): CfnFlowLog = CfnFlowLog.Builder.create(this, id).apply(initializer).build()
