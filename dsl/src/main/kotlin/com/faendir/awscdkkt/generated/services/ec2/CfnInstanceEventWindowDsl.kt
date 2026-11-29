package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnInstanceEventWindow
import software.amazon.awscdk.services.ec2.CfnInstanceEventWindowProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInstanceEventWindow(id: String, initializer: @AwsCdkDsl CfnInstanceEventWindow.() -> Unit = {}): CfnInstanceEventWindow = CfnInstanceEventWindow(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInstanceEventWindow(
  id: String,
  props: CfnInstanceEventWindowProps,
  initializer: @AwsCdkDsl CfnInstanceEventWindow.() -> Unit = {},
): CfnInstanceEventWindow = CfnInstanceEventWindow(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInstanceEventWindow(id: String, initializer: @AwsCdkDsl CfnInstanceEventWindow.Builder.() -> Unit = {}): CfnInstanceEventWindow = CfnInstanceEventWindow.Builder.create(this, id).apply(initializer).build()
