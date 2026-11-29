package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnCustomPermissions
import software.amazon.awscdk.services.quicksight.CfnCustomPermissionsProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCustomPermissions(
  id: String,
  props: CfnCustomPermissionsProps,
  initializer: @AwsCdkDsl CfnCustomPermissions.() -> Unit = {},
): CfnCustomPermissions = CfnCustomPermissions(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCustomPermissions(id: String, initializer: @AwsCdkDsl CfnCustomPermissions.Builder.() -> Unit = {}): CfnCustomPermissions = CfnCustomPermissions.Builder.create(this, id).apply(initializer).build()
