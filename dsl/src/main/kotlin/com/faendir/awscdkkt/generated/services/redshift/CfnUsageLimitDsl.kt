package com.faendir.awscdkkt.generated.services.redshift

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.redshift.CfnUsageLimit
import software.amazon.awscdk.services.redshift.CfnUsageLimitProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUsageLimit(
  id: String,
  props: CfnUsageLimitProps,
  initializer: @AwsCdkDsl CfnUsageLimit.() -> Unit = {},
): CfnUsageLimit = CfnUsageLimit(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUsageLimit(id: String, initializer: @AwsCdkDsl CfnUsageLimit.Builder.() -> Unit = {}): CfnUsageLimit = CfnUsageLimit.Builder.create(this, id).apply(initializer).build()
