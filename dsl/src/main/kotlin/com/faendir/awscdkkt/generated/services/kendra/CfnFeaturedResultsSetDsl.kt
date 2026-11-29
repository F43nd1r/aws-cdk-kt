package com.faendir.awscdkkt.generated.services.kendra

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.kendra.CfnFeaturedResultsSet
import software.amazon.awscdk.services.kendra.CfnFeaturedResultsSetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFeaturedResultsSet(
  id: String,
  props: CfnFeaturedResultsSetProps,
  initializer: @AwsCdkDsl CfnFeaturedResultsSet.() -> Unit = {},
): CfnFeaturedResultsSet = CfnFeaturedResultsSet(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFeaturedResultsSet(id: String, initializer: @AwsCdkDsl CfnFeaturedResultsSet.Builder.() -> Unit = {}): CfnFeaturedResultsSet = CfnFeaturedResultsSet.Builder.create(this, id).apply(initializer).build()
