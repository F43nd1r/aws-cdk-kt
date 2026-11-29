package com.faendir.awscdkkt.generated.services.cases

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cases.CfnCase
import software.amazon.awscdk.services.cases.CfnCaseProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCase(
  id: String,
  props: CfnCaseProps,
  initializer: @AwsCdkDsl CfnCase.() -> Unit = {},
): CfnCase = CfnCase(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCase(id: String, initializer: @AwsCdkDsl CfnCase.Builder.() -> Unit = {}): CfnCase = CfnCase.Builder.create(this, id).apply(initializer).build()
