package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CfnRecordSetGroup
import software.amazon.awscdk.services.route53.CfnRecordSetGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRecordSetGroup(id: String, initializer: @AwsCdkDsl CfnRecordSetGroup.() -> Unit = {}): CfnRecordSetGroup = CfnRecordSetGroup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRecordSetGroup(
  id: String,
  props: CfnRecordSetGroupProps,
  initializer: @AwsCdkDsl CfnRecordSetGroup.() -> Unit = {},
): CfnRecordSetGroup = CfnRecordSetGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRecordSetGroup(id: String, initializer: @AwsCdkDsl CfnRecordSetGroup.Builder.() -> Unit = {}): CfnRecordSetGroup = CfnRecordSetGroup.Builder.create(this, id).apply(initializer).build()
