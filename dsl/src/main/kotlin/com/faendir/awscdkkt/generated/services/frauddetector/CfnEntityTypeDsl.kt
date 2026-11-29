package com.faendir.awscdkkt.generated.services.frauddetector

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.frauddetector.CfnEntityType
import software.amazon.awscdk.services.frauddetector.CfnEntityTypeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEntityType(
  id: String,
  props: CfnEntityTypeProps,
  initializer: @AwsCdkDsl CfnEntityType.() -> Unit = {},
): CfnEntityType = CfnEntityType(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEntityType(id: String, initializer: @AwsCdkDsl CfnEntityType.Builder.() -> Unit = {}): CfnEntityType = CfnEntityType.Builder.create(this, id).apply(initializer).build()
