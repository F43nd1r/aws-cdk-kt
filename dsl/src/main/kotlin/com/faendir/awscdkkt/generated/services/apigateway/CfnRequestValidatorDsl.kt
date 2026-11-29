package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.CfnRequestValidator
import software.amazon.awscdk.services.apigateway.CfnRequestValidatorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRequestValidator(
  id: String,
  props: CfnRequestValidatorProps,
  initializer: @AwsCdkDsl CfnRequestValidator.() -> Unit = {},
): CfnRequestValidator = CfnRequestValidator(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRequestValidator(id: String, initializer: @AwsCdkDsl CfnRequestValidator.Builder.() -> Unit = {}): CfnRequestValidator = CfnRequestValidator.Builder.create(this, id).apply(initializer).build()
