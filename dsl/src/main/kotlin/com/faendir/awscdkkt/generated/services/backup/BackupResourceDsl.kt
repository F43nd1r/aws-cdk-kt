package com.faendir.awscdkkt.generated.services.backup

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.backup.BackupResource
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildBackupResource(initializer: @AwsCdkDsl BackupResource.Builder.() -> Unit = {}): BackupResource = BackupResource.Builder.create().apply(initializer).build()

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildBackupResource(resource: String, initializer: @AwsCdkDsl BackupResource.Builder.() -> Unit = {}): BackupResource = BackupResource.Builder.create(resource).apply(initializer).build()

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildBackupResource(resource: String, initializer: @AwsCdkDsl BackupResource.Builder.() -> Unit = {}): BackupResource = BackupResource.Builder.create(resource, this).apply(initializer).build()
