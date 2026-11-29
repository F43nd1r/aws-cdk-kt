package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.logs.CfnLogGroup
import software.amazon.awscdk.services.logs.CfnLogGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLogGroup(id: String, initializer: @AwsCdkDsl CfnLogGroup.() -> Unit = {}): CfnLogGroup = CfnLogGroup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLogGroup(
  id: String,
  props: CfnLogGroupProps,
  initializer: @AwsCdkDsl CfnLogGroup.() -> Unit = {},
): CfnLogGroup = CfnLogGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLogGroup(id: String, initializer: @AwsCdkDsl CfnLogGroup.Builder.() -> Unit = {}): CfnLogGroup = CfnLogGroup.Builder.create(this, id).apply(initializer).build()
