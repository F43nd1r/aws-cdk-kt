package com.faendir.awscdkkt.generated.interfaces.workspaces

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.workspaces.DirectoryReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDirectoryReference(initializer: @AwsCdkDsl DirectoryReference.Builder.() -> Unit = {}): DirectoryReference = DirectoryReference.Builder().apply(initializer).build()
