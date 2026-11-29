package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnCustomization
import software.amazon.awscdk.services.quicksight.CfnCustomizationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCustomization(
  id: String,
  props: CfnCustomizationProps,
  initializer: @AwsCdkDsl CfnCustomization.() -> Unit = {},
): CfnCustomization = CfnCustomization(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCustomization(id: String, initializer: @AwsCdkDsl CfnCustomization.Builder.() -> Unit = {}): CfnCustomization = CfnCustomization.Builder.create(this, id).apply(initializer).build()
