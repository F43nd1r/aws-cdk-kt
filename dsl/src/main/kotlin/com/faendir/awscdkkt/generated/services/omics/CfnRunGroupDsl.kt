package com.faendir.awscdkkt.generated.services.omics

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.omics.CfnRunGroup
import software.amazon.awscdk.services.omics.CfnRunGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRunGroup(id: String, initializer: @AwsCdkDsl CfnRunGroup.() -> Unit = {}): CfnRunGroup = CfnRunGroup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRunGroup(
  id: String,
  props: CfnRunGroupProps,
  initializer: @AwsCdkDsl CfnRunGroup.() -> Unit = {},
): CfnRunGroup = CfnRunGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRunGroup(id: String, initializer: @AwsCdkDsl CfnRunGroup.Builder.() -> Unit = {}): CfnRunGroup = CfnRunGroup.Builder.create(this, id).apply(initializer).build()
