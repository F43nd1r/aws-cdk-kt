package com.faendir.awscdkkt.generated.services.translate

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.translate.CfnTerminology
import software.amazon.awscdk.services.translate.CfnTerminologyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTerminology(
  id: String,
  props: CfnTerminologyProps,
  initializer: @AwsCdkDsl CfnTerminology.() -> Unit = {},
): CfnTerminology = CfnTerminology(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTerminology(id: String, initializer: @AwsCdkDsl CfnTerminology.Builder.() -> Unit = {}): CfnTerminology = CfnTerminology.Builder.create(this, id).apply(initializer).build()
