package com.faendir.awscdkkt.generated.services.redshift

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.redshift.CfnQEV2IdcApplication
import software.amazon.awscdk.services.redshift.CfnQEV2IdcApplicationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnQEV2IdcApplication(
  id: String,
  props: CfnQEV2IdcApplicationProps,
  initializer: @AwsCdkDsl CfnQEV2IdcApplication.() -> Unit = {},
): CfnQEV2IdcApplication = CfnQEV2IdcApplication(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnQEV2IdcApplication(id: String, initializer: @AwsCdkDsl CfnQEV2IdcApplication.Builder.() -> Unit = {}): CfnQEV2IdcApplication = CfnQEV2IdcApplication.Builder.create(this, id).apply(initializer).build()
