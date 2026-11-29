package com.faendir.awscdkkt.generated.services.transcribe

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.transcribe.CfnCallAnalyticsCategory
import software.amazon.awscdk.services.transcribe.CfnCallAnalyticsCategoryProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCallAnalyticsCategory(
  id: String,
  props: CfnCallAnalyticsCategoryProps,
  initializer: @AwsCdkDsl CfnCallAnalyticsCategory.() -> Unit = {},
): CfnCallAnalyticsCategory = CfnCallAnalyticsCategory(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCallAnalyticsCategory(id: String, initializer: @AwsCdkDsl CfnCallAnalyticsCategory.Builder.() -> Unit = {}): CfnCallAnalyticsCategory = CfnCallAnalyticsCategory.Builder.create(this, id).apply(initializer).build()
