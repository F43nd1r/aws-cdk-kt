package com.faendir.awscdkkt.generated.services.connect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connect.CfnTestCase
import software.amazon.awscdk.services.connect.CfnTestCaseProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTestCase(
  id: String,
  props: CfnTestCaseProps,
  initializer: @AwsCdkDsl CfnTestCase.() -> Unit = {},
): CfnTestCase = CfnTestCase(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTestCase(id: String, initializer: @AwsCdkDsl CfnTestCase.Builder.() -> Unit = {}): CfnTestCase = CfnTestCase.Builder.create(this, id).apply(initializer).build()
