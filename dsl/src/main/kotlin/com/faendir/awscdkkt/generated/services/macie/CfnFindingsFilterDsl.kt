package com.faendir.awscdkkt.generated.services.macie

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.macie.CfnFindingsFilter
import software.amazon.awscdk.services.macie.CfnFindingsFilterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFindingsFilter(
  id: String,
  props: CfnFindingsFilterProps,
  initializer: @AwsCdkDsl CfnFindingsFilter.() -> Unit = {},
): CfnFindingsFilter = CfnFindingsFilter(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFindingsFilter(id: String, initializer: @AwsCdkDsl CfnFindingsFilter.Builder.() -> Unit = {}): CfnFindingsFilter = CfnFindingsFilter.Builder.create(this, id).apply(initializer).build()
