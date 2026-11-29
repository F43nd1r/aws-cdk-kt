package com.faendir.awscdkkt.generated.services.workspaces

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.workspaces.CfnDirectory
import software.amazon.awscdk.services.workspaces.CfnDirectoryProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDirectory(id: String, initializer: @AwsCdkDsl CfnDirectory.() -> Unit = {}): CfnDirectory = CfnDirectory(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDirectory(
  id: String,
  props: CfnDirectoryProps,
  initializer: @AwsCdkDsl CfnDirectory.() -> Unit = {},
): CfnDirectory = CfnDirectory(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDirectory(id: String, initializer: @AwsCdkDsl CfnDirectory.Builder.() -> Unit = {}): CfnDirectory = CfnDirectory.Builder.create(this, id).apply(initializer).build()
