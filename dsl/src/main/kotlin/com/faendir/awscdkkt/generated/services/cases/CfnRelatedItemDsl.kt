package com.faendir.awscdkkt.generated.services.cases

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cases.CfnRelatedItem
import software.amazon.awscdk.services.cases.CfnRelatedItemProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRelatedItem(
  id: String,
  props: CfnRelatedItemProps,
  initializer: @AwsCdkDsl CfnRelatedItem.() -> Unit = {},
): CfnRelatedItem = CfnRelatedItem(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRelatedItem(id: String, initializer: @AwsCdkDsl CfnRelatedItem.Builder.() -> Unit = {}): CfnRelatedItem = CfnRelatedItem.Builder.create(this, id).apply(initializer).build()
