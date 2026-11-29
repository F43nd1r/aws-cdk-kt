package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnBrand
import software.amazon.awscdk.services.quicksight.CfnBrandProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBrand(
  id: String,
  props: CfnBrandProps,
  initializer: @AwsCdkDsl CfnBrand.() -> Unit = {},
): CfnBrand = CfnBrand(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBrand(id: String, initializer: @AwsCdkDsl CfnBrand.Builder.() -> Unit = {}): CfnBrand = CfnBrand.Builder.create(this, id).apply(initializer).build()
