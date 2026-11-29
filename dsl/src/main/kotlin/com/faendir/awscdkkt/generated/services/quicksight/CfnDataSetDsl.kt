package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnDataSet
import software.amazon.awscdk.services.quicksight.CfnDataSetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataSet(id: String, initializer: @AwsCdkDsl CfnDataSet.() -> Unit = {}): CfnDataSet = CfnDataSet(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataSet(
  id: String,
  props: CfnDataSetProps,
  initializer: @AwsCdkDsl CfnDataSet.() -> Unit = {},
): CfnDataSet = CfnDataSet(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDataSet(id: String, initializer: @AwsCdkDsl CfnDataSet.Builder.() -> Unit = {}): CfnDataSet = CfnDataSet.Builder.create(this, id).apply(initializer).build()
