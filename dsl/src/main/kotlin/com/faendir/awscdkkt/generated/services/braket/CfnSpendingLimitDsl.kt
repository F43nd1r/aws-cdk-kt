package com.faendir.awscdkkt.generated.services.braket

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.braket.CfnSpendingLimit
import software.amazon.awscdk.services.braket.CfnSpendingLimitProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSpendingLimit(
  id: String,
  props: CfnSpendingLimitProps,
  initializer: @AwsCdkDsl CfnSpendingLimit.() -> Unit = {},
): CfnSpendingLimit = CfnSpendingLimit(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSpendingLimit(id: String, initializer: @AwsCdkDsl CfnSpendingLimit.Builder.() -> Unit = {}): CfnSpendingLimit = CfnSpendingLimit.Builder.create(this, id).apply(initializer).build()
