package com.faendir.awscdkkt.generated.services.qbusiness

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.qbusiness.CfnPermission
import software.amazon.awscdk.services.qbusiness.CfnPermissionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPermission(
  id: String,
  props: CfnPermissionProps,
  initializer: @AwsCdkDsl CfnPermission.() -> Unit = {},
): CfnPermission = CfnPermission(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPermission(id: String, initializer: @AwsCdkDsl CfnPermission.Builder.() -> Unit = {}): CfnPermission = CfnPermission.Builder.create(this, id).apply(initializer).build()
