package com.faendir.awscdkkt.generated.services.smsvoice

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.smsvoice.CfnOptOutList
import software.amazon.awscdk.services.smsvoice.CfnOptOutListProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOptOutList(id: String, initializer: @AwsCdkDsl CfnOptOutList.() -> Unit = {}): CfnOptOutList = CfnOptOutList(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOptOutList(
  id: String,
  props: CfnOptOutListProps,
  initializer: @AwsCdkDsl CfnOptOutList.() -> Unit = {},
): CfnOptOutList = CfnOptOutList(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOptOutList(id: String, initializer: @AwsCdkDsl CfnOptOutList.Builder.() -> Unit = {}): CfnOptOutList = CfnOptOutList.Builder.create(this, id).apply(initializer).build()
