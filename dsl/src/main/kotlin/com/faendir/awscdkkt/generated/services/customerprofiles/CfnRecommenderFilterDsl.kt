package com.faendir.awscdkkt.generated.services.customerprofiles

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.customerprofiles.CfnRecommenderFilter
import software.amazon.awscdk.services.customerprofiles.CfnRecommenderFilterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRecommenderFilter(
  id: String,
  props: CfnRecommenderFilterProps,
  initializer: @AwsCdkDsl CfnRecommenderFilter.() -> Unit = {},
): CfnRecommenderFilter = CfnRecommenderFilter(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRecommenderFilter(id: String, initializer: @AwsCdkDsl CfnRecommenderFilter.Builder.() -> Unit = {}): CfnRecommenderFilter = CfnRecommenderFilter.Builder.create(this, id).apply(initializer).build()
