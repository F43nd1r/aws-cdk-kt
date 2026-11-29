package com.faendir.awscdkkt.generated.services.personalize

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.personalize.CfnFilter
import software.amazon.awscdk.services.personalize.CfnFilterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFilter(
  id: String,
  props: CfnFilterProps,
  initializer: @AwsCdkDsl CfnFilter.() -> Unit = {},
): CfnFilter = CfnFilter(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFilter(id: String, initializer: @AwsCdkDsl CfnFilter.Builder.() -> Unit = {}): CfnFilter = CfnFilter.Builder.create(this, id).apply(initializer).build()
