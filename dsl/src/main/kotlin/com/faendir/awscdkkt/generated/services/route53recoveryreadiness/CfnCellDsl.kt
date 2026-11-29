package com.faendir.awscdkkt.generated.services.route53recoveryreadiness

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53recoveryreadiness.CfnCell
import software.amazon.awscdk.services.route53recoveryreadiness.CfnCellProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCell(id: String, initializer: @AwsCdkDsl CfnCell.() -> Unit = {}): CfnCell = CfnCell(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCell(
  id: String,
  props: CfnCellProps,
  initializer: @AwsCdkDsl CfnCell.() -> Unit = {},
): CfnCell = CfnCell(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCell(id: String, initializer: @AwsCdkDsl CfnCell.Builder.() -> Unit = {}): CfnCell = CfnCell.Builder.create(this, id).apply(initializer).build()
