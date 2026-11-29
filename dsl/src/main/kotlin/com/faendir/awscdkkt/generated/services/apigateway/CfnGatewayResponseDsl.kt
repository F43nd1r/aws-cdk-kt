package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.CfnGatewayResponse
import software.amazon.awscdk.services.apigateway.CfnGatewayResponseProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGatewayResponse(
  id: String,
  props: CfnGatewayResponseProps,
  initializer: @AwsCdkDsl CfnGatewayResponse.() -> Unit = {},
): CfnGatewayResponse = CfnGatewayResponse(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGatewayResponse(id: String, initializer: @AwsCdkDsl CfnGatewayResponse.Builder.() -> Unit = {}): CfnGatewayResponse = CfnGatewayResponse.Builder.create(this, id).apply(initializer).build()
