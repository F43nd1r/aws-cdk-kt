package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CfnLayerVersionPermission
import software.amazon.awscdk.services.lambda.CfnLayerVersionPermissionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLayerVersionPermission(
  id: String,
  props: CfnLayerVersionPermissionProps,
  initializer: @AwsCdkDsl CfnLayerVersionPermission.() -> Unit = {},
): CfnLayerVersionPermission = CfnLayerVersionPermission(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLayerVersionPermission(id: String, initializer: @AwsCdkDsl CfnLayerVersionPermission.Builder.() -> Unit = {}): CfnLayerVersionPermission = CfnLayerVersionPermission.Builder.create(this, id).apply(initializer).build()
